package com.shuttle.linkedIn.commonAuth.auth;


public class AuthContextHolder {

    private static final ThreadLocal<AuthContext> currentUserAuthContext = new ThreadLocal<>();

    public static AuthContext getCurrentUserAuthContext() {
        return currentUserAuthContext.get();
    }

    public static Long getCurrentUserId() { return currentUserAuthContext.get().getUserId();}

    static void setCurrentUserAuthContext(AuthContext context) {
        currentUserAuthContext.set(context);
    }

    static void clear() {
        currentUserAuthContext.remove();
    }
}
