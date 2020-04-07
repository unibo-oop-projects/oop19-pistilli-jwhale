package jwhale.model.connector;

public class Test {

    public static void main(String[] args) {
       NetworkConnector n = new NetworkConnector("http://192.168.153.148", "2375");
       try {
           n.connect();
       } catch(Exception e) {
           e.printStackTrace();
       }


    }

}
