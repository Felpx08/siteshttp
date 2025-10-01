import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.nio.charset.*;
import java.net.InetSocketAddress;

public class Servidor {

    // --- HTML Pages (Conteúdo das Rotas) ---

    // 1. index.html (Página Principal)
    private static final String INDEX_HTML = """
        <!DOCTYPE html>
        <html lang="pt-br">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Portal do Felipe</title>
            <style>
                /* CSS para todas as páginas */
                * {
                    box-shadow: 0 4px 10px rgb(0, 255, 242);
                }
                
                body {
                    background: linear-gradient(135deg, rgb(0, 0, 0), aqua ); 
                    text-align: center;
                    background-color: transparent; 
                    min-height: 100vh; 
                    margin: 0;
                    padding: 20px 0;
                    font-family: sans-serif;
                }

                h1 {
                    color:rgb(240, 240, 240);
                    background-color: rgba(0, 0, 0, 0.8);
                    display: inline-block;
                    padding: 10px 20px;
                    border-radius: 10px;
                }
                
                h2 {
                    color: rgb(0, 238, 255);
                    margin-top: 0;
                }

                .botao, .conteudo {
                    background-color: rgb(0, 0, 0); 
                }

                .botao {
                    display: inline-block;
                    margin: 15px;
                    padding: 20px;
                    background-color: rgb(0, 238, 255);
                    color:rgb(0, 0, 0);
                    text-decoration: none;
                    border-radius: 30px;
                    box-shadow: 0 4px 10px rgb(255, 255, 255);
                    transition: all 0.3s ease;
                    font-weight: bold;
                }

                .botao:hover {
                    background-color: rgb(243, 243, 243);
                    box-shadow: 0 4px 10px rgb(0, 225, 255);
                }

                .conteudo {
                    color: rgb(240, 240, 240);
                    padding: 20px;
                    margin: 50px auto;
                    border-radius: 10px;
                    max-width: 400px;
                }

                .conteudo ul {
                    list-style: none;
                    padding: 0;
                }

                .conteudo li {
                    padding: 5px 0;
                    border-bottom: 1px dashed rgba(0, 238, 255, 0.5);
                }
            </style>
        </head>
        <body>
            <h1>Bem-vindo ao portal do Felipe</h1>
            
            <a href="/jogos" class="botao"> jogos</a>
            <a href="/series" class="botao"> Séries </a>
            <a href="/musicas" class="botao"> musica </a>
        </body>
        </html>
        """;

    // 2. jogos.html
    private static final String JOGOS_HTML = INDEX_HTML.replace("<h1>Bem-vindo ao portal do Felipe</h1>", "")
            .replace("<a href=\"/jogos\" class=\"botao\"> jogos</a>", "")
            .replace("<a href=\"/series\" class=\"botao\"> Séries </a>", "")
            .replace("<a href=\"/musicas\" class=\"botao\"> musica </a>", "")
            .replace("</body>", """
            <div id="jogos" class="conteudo">
                <h2>Jogos Populares</h2>
                <ul>
                    <li>Fortnite</li>
                    <li>Minecraft</li>
                    <li>Free Fire</li>
                    <li>Roblox</li>
                </ul>
            </div>
            <a href="/" class="botao"> voltar</a>
        </body>
        """);

    // 3. series.html
    private static final String SERIES_HTML = INDEX_HTML.replace("<h1>Bem-vindo ao portal do Felipe</h1>", "")
            .replace("<a href=\"/jogos\" class=\"botao\"> jogos</a>", "")
            .replace("<a href=\"/series\" class=\"botao\"> Séries </a>", "")
            .replace("<a href=\"/musicas\" class=\"botao\"> musica </a>", "")
            .replace("</body>", """
            <div id="series" class="conteudo">
                <h2>Séries Mais Assistidas</h2>
                <ul>
                    <li>Stranger Things</li>
                    <li>Breaking Bad</li>
                    <li>Game of Thrones</li>
                    <li>One Piece</li>
                </ul>
            </div>
            <a href="/" class="botao"> voltar </a>
        </body>
        """);

    // 4. musicas.html
    private static final String MUSICAS_HTML = INDEX_HTML.replace("<h1>Bem-vindo ao portal do Felipe</h1>", "")
            .replace("<a href=\"/jogos\" class=\"botao\"> jogos</a>", "")
            .replace("<a href=\"/series\" class=\"botao\"> Séries </a>", "")
            .replace("<a href=\"/musicas\" class=\"botao\"> musica </a>", "")
            .replace("</body>", """
            <div id="musicas" class="conteudo">
                <h2>Músicas do Momento</h2>
                <ul>
                    <li>Taylor Swift - Hit</li>
                    <li>Travis Scott - Hit</li>
                    <li>Anitta - Hit</li>
                    <li>Post Malone - Hit</li>
                </ul>
            </div>
            <a href="/" class="botao"> voltar </a>
        </body>
        """);


    // --- Main Server Logic ---

    public static void main(String[] args) throws Exception {
        System.out.println("Iniciando servidor na porta 8080...");

        // Escuta em todas as interfaces de rede
        HttpServer servidor = HttpServer.create(new InetSocketAddress("0.0.0.0", 8080), 0);

        // Rotas fixas (HTML do portal)
        servidor.createContext("/", troca -> enviarResposta(troca, INDEX_HTML));
        servidor.createContext("/index", troca -> enviarResposta(troca, INDEX_HTML)); // Rota /index aponta para o mesmo conteúdo
        servidor.createContext("/jogos", troca -> enviarResposta(troca, JOGOS_HTML));
        servidor.createContext("/series", troca -> enviarResposta(troca, SERIES_HTML));
        servidor.createContext("/musicas", troca -> enviarResposta(troca, MUSICAS_HTML));

        // Suas outras rotas originais (apenas como exemplo, sem o CSS do portal)
        servidor.createContext("/sobre", troca -> enviarResposta(troca, "<h1> sobre </h1>"));
        servidor.createContext("/contato", troca -> enviarResposta(troca, "<h2> contato </h2>" ));
        servidor.createContext("/ajuda", troca -> enviarResposta(troca, "<h2> Ligue para 0800 </h2>" ));
        servidor.createContext("/servicos", troca -> enviarResposta(troca, "<h2> 11934624257 </h2>" ));
        servidor.createContext("/agradecimentos", troca -> enviarResposta(troca, "<h2> Valeu goat </h2>" ));

        // Rotas dinâmicas
        servidor.createContext("/boasvindas", troca -> {
            String consulta = troca.getRequestURI().getQuery();
            String nome = "visitante"; // Default
            if (consulta != null && consulta.startsWith("nome=")) {
                nome = consulta.replace("nome=" , "");
            }
            String resposta = "<h1>Seja bem-vindo, " + nome + "!</h1>";
            enviarResposta(troca, resposta);
        });


        // iniciar o servidor
        servidor.start();
        System.out.println("Servidor ativo. Acesse: http://localhost:8080/");

        // Manter o servidor ativo
        while(true){
            Thread.sleep(1000);
        }
    }

    // --- Resposta HTTP Helper Method ---

    public static void enviarResposta(com.sun.net.httpserver.HttpExchange troca, String resposta) throws java.io.IOException {
        byte[] bytes;
        bytes = resposta.getBytes(StandardCharsets.UTF_8);

        // Confirmação de que deu certo e o tamanho da mensagem
        // Corrigido: 'UFT-8' para 'UTF-8'
        troca.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        troca.sendResponseHeaders(200, bytes.length);

        // Envio para o cliente do resultado
        try(OutputStream os = troca.getResponseBody()) {
            // Escreve a mensagem para o cliente
            os.write(bytes);
        }
    }
}