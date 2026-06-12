package com.its.esercizio1;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/operazioni")

public class OperazioniController {
    @GetMapping ("/somma")
    public Integer Somma (@RequestParam Integer num1, @RequestParam Integer num2){
        return num1 +num2;
    }
    @GetMapping("/sottrazione")
    public Integer Sottrazione (@RequestParam Integer num1, @RequestParam Integer num2){
        return num1 - num2;
    }
    @GetMapping("/moltiplicazione")
    public Integer Moltiplicazione (@RequestParam Integer num1, @RequestParam Integer num2){
        return num1 * num2;
    }
    @GetMapping("/divisione")
    public String Divisione (@RequestParam Double num1, @RequestParam Double num2){

        if (num2 == 0.0) {
            return "Errore: il numero 2 non può essere 0";
        }

        double calcolo = num1 / num2;
        String risultatoStr = String.valueOf(calcolo);
        return String.valueOf(calcolo);
    }
    @GetMapping("/calcola")
    public String calcolaUnico(
            @RequestParam Double num1,
            @RequestParam Double num2,
            @RequestParam String operazione) {


        switch (operazione.toLowerCase()) {
            case "somma":
            case "+":

                return String.valueOf(num1.intValue() + num2.intValue());

            case "sottrazione":
            case "-":
                return String.valueOf(num1.intValue() - num2.intValue());

            case "moltiplicazione":
            case "*":
                return String.valueOf(num1.intValue() * num2.intValue());

            case "divisione":
            case "/":

                return Divisione(num1, num2);

            default:
                return "Errore: Operazione non riconosciuta. Usa somma, sottrazione, moltiplicazione o divisione.";
        }
    }
}


