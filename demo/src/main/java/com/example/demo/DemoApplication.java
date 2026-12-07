// App.java: ponto de entrada (equivale ao express() + app.listen)
@SpringBootApplication
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}

// Usuario.java: o "formato" do objeto (em JS isso nem existe)
public record Usuario(Long id, String nome, String email) {}

// UsuarioController.java: as rotas
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final List<Usuario> usuarios = new ArrayList<>();

    @GetMapping
    public List<Usuario> listar() {
        return usuarios; // vira JSON automaticamente
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscar(@PathVariable Long id) {
        return usuarios.stream()
                .filter(u -> u.id().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Usuario> criar(@RequestBody Usuario dados) {
        Usuario novo = new Usuario((long) usuarios.size() + 1, dados.nome(), dados.email());
        usuarios.add(novo);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }
}