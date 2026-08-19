package Structural;

//Subject
interface Service {
 void request();
}

//Real Subject
class RealService implements Service {
 public void request() {
     System.out.println("Real service: Request processed!");
 }
}

//Proxy (controls access)
class ServiceProxy implements Service {
 private RealService realService;
 private final boolean allowed;

 public ServiceProxy(boolean allowed) {
     this.allowed = allowed;
 }

 public void request() {
     if (!allowed) {
         System.out.println("Proxy: Access denied!");
         return;
     }

     if (realService == null) {
         realService = new RealService(); // create only when needed (lazy)
     }
     System.out.println("Proxy: Access granted!");
     realService.request();
 }
}

//Client
public class proxy {
 public static void main(String[] args) {
     Service s1 = new ServiceProxy(false);
     s1.request();

     System.out.println("----");

     Service s2 = new ServiceProxy(true);
     s2.request();
     s2.request(); // RealService not created again
 }
}