package helper;

import com.warrenstrange.googleauth.GoogleAuthenticator;

public class AuthenticatorAppHelper {
    public String getCurrentCode(String secretKey) {
        return String.format("%06d", 
            new GoogleAuthenticator().getTotpPassword(secretKey));
    }
}
