package petshopSpring.controller;



import com.elastech.petshop.model.Pet;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/pets")
public class PetController {

    // 1
    @GetMapping
    public String boasVindas() {
        return "Bem-vinda ao Pet Shop Elas Tech!";
    }

    // 2
    @GetMapping("/horario")
    public String horario() {
        return "Abrimos de segunda a sábado, das 8h às 18h.";
    }

    // 3
    @GetMapping("/destaque")
    public Pet destaque() {
        return new Pet("Thor", "Cachorro", 3);
    }

    // 4
    @GetMapping("/adotar/{nome}")
    public String adotar(@PathVariable String nome) {
        return "Parabéns! Você adotou " + nome + "!";
    }

    // 5
    @GetMapping("/banho")
    public String banho(@RequestParam(defaultValue = "Seu pet") String pet) {
        return pet + " está tomando banho!";
    }

    // 6
    @GetMapping("/novo/{nome}")
    public Pet novo(@PathVariable String nome) {
        return new Pet(nome, "Gato", 1);
    }

    // 7
    @GetMapping("/idade-humana")
    public String idadeHumana(@RequestParam int anos) {
        int idadeHumana = anos * 7;
        return anos + " anos de pet equivalem a " + idadeHumana + " anos humanos!";
    }

    // Desafio
    @GetMapping("/consulta")
    public String consulta(@RequestParam String pet, @RequestParam String vet) {
        return pet + " tem consulta com a Dra. " + vet + "!";
    }
}