package net.borisshoes.linksinchat;

import org.junit.jupiter.api.Test;

import java.net.URI;

import static net.borisshoes.linksinchat.Linksinchat.ensureHttpsAndValidate;
import static org.junit.jupiter.api.Assertions.*;

class LinkValidationTest {

   @Test
   void acceptsHttpAndHttpsLinks(){
      URI https = ensureHttpsAndValidate("https://example.com/page?q=1#top");
      assertNotNull(https);
      assertEquals("https", https.getScheme());
      assertEquals("example.com", https.getHost());
      assertEquals("/page", https.getPath());
      assertEquals("q=1", https.getQuery());

      URI http = ensureHttpsAndValidate("http://example.com");
      assertNotNull(http);
      assertEquals("http", http.getScheme());
   }

   @Test
   void addsHttpsWhenTheSchemeIsMissing(){
      assertEquals("https://example.com/docs", String.valueOf(ensureHttpsAndValidate("example.com/docs")));
      assertEquals("https://www.example.com", String.valueOf(ensureHttpsAndValidate("www.example.com")));
   }

   @Test
   void keepsPortsWhenTheSchemeIsAdded(){
      URI uri = ensureHttpsAndValidate("localhost:8080/map");
      assertNotNull(uri);
      assertEquals("localhost", uri.getHost());
      assertEquals(8080, uri.getPort());
      assertEquals("/map", uri.getPath());
   }

   @Test
   void schemeCheckIgnoresCase(){
      URI uri = ensureHttpsAndValidate("HTTPS://Example.com");
      assertNotNull(uri);
      assertEquals("Example.com", uri.getHost());
   }

   @Test
   void trimsSurroundingWhitespace(){
      assertEquals("https://example.com", String.valueOf(ensureHttpsAndValidate("   https://example.com   ")));
   }

   @Test
   void rejectsSchemesOtherThanHttp(){
      assertNull(ensureHttpsAndValidate("ftp://example.com/file"));
      assertNull(ensureHttpsAndValidate("file:///C:/Windows/System32"));
      assertNull(ensureHttpsAndValidate("javascript://example.com/%0Aalert(1)"));
   }

   @Test
   void rejectsLinksWithoutAHost(){
      assertNull(ensureHttpsAndValidate("https://"));
      assertNull(ensureHttpsAndValidate("https:///path/only"));
      // Gets https:// added, but what follows is not a host
      assertNull(ensureHttpsAndValidate("javascript:alert(1)"));
   }

   @Test
   void rejectsEmptyInput(){
      assertNull(ensureHttpsAndValidate(null));
      assertNull(ensureHttpsAndValidate(""));
      assertNull(ensureHttpsAndValidate("   "));
   }

   @Test
   void rejectsTextThatIsNotALink(){
      assertNull(ensureHttpsAndValidate("not a link"));
      assertNull(ensureHttpsAndValidate("https://exa mple.com"));
   }
}
