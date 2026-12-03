import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ServidorAPI {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);

        server.createContext("/api/clientes", exchange -> {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                enviarResposta(exchange, 405, "{\"erro\":\"Metodo nao permitido\"}");
                return;
            }

            String corpo;
            try (InputStream is = exchange.getRequestBody()) {
                corpo = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            }

            String nome = extrairCampo(corpo, "nome");
            String telefone = extrairCampo(corpo, "telefone");
            String email = extrairCampo(corpo, "email");

            if (nome.isEmpty() || telefone.isEmpty() || email.isEmpty()) {
                enviarResposta(exchange, 400, "{\"erro\":\"Preencha nome, telefone e email\"}");
                return;
            }

            ClienteDAO dao = new ClienteDAO();
            boolean salvou = dao.inserir(new Cliente(nome, telefone, email));

            if (salvou) {
                enviarResposta(exchange, 201, "{\"mensagem\":\"Cliente cadastrado com sucesso!\"}");
            } else {
                enviarResposta(exchange, 500, "{\"erro\":\"Erro ao salvar no banco de dados\"}");
            }
        });

        server.setExecutor(null);
        server.start();
        System.out.println("Servidor Java rodando em http://localhost:8081");
    }

    private static String extrairCampo(String json, String chave) {
        Pattern p = Pattern.compile("\"" + chave + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher m = p.matcher(json);
        return m.find() ? m.group(1).trim() : "";
    }

    private static void enviarResposta(HttpExchange exchange, int status, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}