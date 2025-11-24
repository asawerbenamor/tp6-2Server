package rmiServer;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;
import java.rmi.registry.LocateRegistry;

import rmiService.BanqueImpl;

public class BanqueServer {

    public static void main(String[] args) {
        try {

            // Démarrer le RMI Registry dans la JVM sur le port 1099
            LocateRegistry.createRegistry(1099);
            System.out.println("Registry RMI démarré dans la JVM sur le port 1099");

            // Configuration JNDI
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.rmi.registry.RegistryContextFactory");
            env.put(Context.PROVIDER_URL, "rmi://localhost:1099");

            // Création du contexte JNDI
            InitialContext ctx = new InitialContext(env);

            // Création du service et enregistrement via JNDI
            BanqueImpl service = new BanqueImpl();
            ctx.rebind("BanqueJNDI", service);

            System.out.println("Serveur RMI démarré avec JNDI et objet BanqueImpl bindé...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
