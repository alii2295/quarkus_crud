import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;
import java.io.FileWriter;

public class GenerateKeys {
    public static void main(String[] args) throws Exception {
        // Générer la paire de clés RSA
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        KeyPair pair = keyGen.generateKeyPair();
        PrivateKey privateKey = pair.getPrivate();
        PublicKey publicKey = pair.getPublic();

        // Sauvegarder la clé privée
        String privateKeyContent = "-----BEGIN PRIVATE KEY-----\n" +
                Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(privateKey.getEncoded()) +
                "\n-----END PRIVATE KEY-----";

        try (FileWriter writer = new FileWriter("privateKey.pem")) {
            writer.write(privateKeyContent);
        }

        // Sauvegarder la clé publique
        String publicKeyContent = "-----BEGIN PUBLIC KEY-----\n" +
                Base64.getMimeEncoder(64, "\n".getBytes()).encodeToString(publicKey.getEncoded()) +
                "\n-----END PUBLIC KEY-----";

        try (FileWriter writer = new FileWriter("publicKey.pem")) {
            writer.write(publicKeyContent);
        }

        System.out.println("Clés générées avec succès !");
        System.out.println("privateKey.pem créé");
        System.out.println("publicKey.pem créé");
    }
}