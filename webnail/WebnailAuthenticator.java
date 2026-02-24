package webnail;
import java.util.Set;
import org.bzdev.ejws.*;


public class WebnailAuthenticator extends EjwsBasicAuthenticator {
    public WebnailAuthenticator(EmbeddedWebServer ews, String password) {
	super(ews, "webnail");
	Set<String> roles = Set.of("writer");
	add("main", password, roles);
	add("remote", "remote", Set.of("remote"));
	add("standalone", "standalone", Set.of("default"));
    }

    /*
    @Override
    public boolean  checkCredentials(String username, String password) {
	if (username.equals("maestro")) {
	    return super.checkCredentials(username, password);
	} else {
	    // a superlass will automatically create a Principal
	    // from information in the HTTP headers.
	    return true;
	}
    }
    */
}
