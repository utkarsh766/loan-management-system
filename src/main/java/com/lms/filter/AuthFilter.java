package com.lms.filter;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Protects every URL. Registered in web.xml for "/*".
 *
 *  - Public pages and login/register servlets can be opened by anyone.
 *  - Everything else needs a logged-in session.
 *  - Admin pages and servlets also need the ADMIN role.
 *
 * Paths are compared exactly (not with contains()), so a URL like
 * /jsp/adminDashboard.jsp;login.jsp cannot trick the filter.
 */
public class AuthFilter implements Filter {

    private static final Set<String> PUBLIC_PATHS = new HashSet<>(Arrays.asList(
            "/", "/index.jsp",
            "/jsp/login.jsp", "/jsp/register.jsp", "/jsp/adminLogin.jsp", "/jsp/error.jsp",
            "/LoginServlet", "/RegisterServlet", "/AdminLoginServlet"));

    private static final String[] PUBLIC_PREFIXES = {"/css/", "/js/", "/images/"};

    private static final Set<String> ADMIN_PATHS = new HashSet<>(Arrays.asList(
            "/jsp/adminDashboard.jsp", "/LoanApproveServlet", "/LoanRejectServlet"));

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // do not let the browser cache protected pages (back button after logout)
        res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        res.setHeader("Pragma", "no-cache");
        res.setDateHeader("Expires", 0);

        String path = req.getRequestURI().substring(req.getContextPath().length());
        int semicolon = path.indexOf(';');          // remove ;jsessionid=... and other path parameters
        if (semicolon >= 0) {
            path = path.substring(0, semicolon);
        }

        if (isPublic(path)) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        boolean loggedIn = session != null && session.getAttribute("userId") != null;

        if (!loggedIn) {
            res.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        if (ADMIN_PATHS.contains(path)) {
            Object role = session.getAttribute("role");
            if (role == null || !"ADMIN".equalsIgnoreCase(role.toString())) {
                res.sendRedirect(req.getContextPath() + "/jsp/login.jsp");
                return;
            }
        }

        chain.doFilter(request, response);
    }

    private boolean isPublic(String path) {
        if (PUBLIC_PATHS.contains(path)) {
            return true;
        }
        for (String prefix : PUBLIC_PREFIXES) {
            if (path.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }
}
