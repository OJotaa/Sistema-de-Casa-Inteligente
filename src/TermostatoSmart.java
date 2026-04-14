public class TermostatoSmart implements DispositivoLigavel, SensorTemperatura{

    private boolean ligado = false;     // Controla se está ligado ou desligado
    private double temperatura = 25;    // Temperatura inicial


    @Override
    public void ligar() {
        ligado = true;      // Ligou o Sistema
        System.out.println("Termostato ligado!");
    }

    @Override
    public void desligar() {
        ligado = false;     // Desligou o Sistema
        System.out.println("Termostato desligado!");
    }

    @Override
    public double lerTemperatura() {
        if (ligado) {       // Se ligado = Lê temperatura
            return temperatura;
        } else {            // Se desligado
            System.out.println("Termostato desligado. Não é possível ler a temperatura.");
            return 0;
        }
    }
}