import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class TempoPassado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Definindo o formato de entrada da data
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        System.out.println("Digite a data inicial no formato dd/MM/yyyy HH:mm:ss");
        String entrada = scanner.nextLine();

        // Convertendo a string em LocalDateTime
        LocalDateTime dataInicial;
        try {
            dataInicial = LocalDateTime.parse(entrada, formatter);
        } catch (Exception e) {
            System.out.println("Formato inválido! Use: dd/MM/yyyy HH:mm:ss (ex: 01/01/2024 15:30:00)");
            return;
        }

        // Pegando o momento atual
        LocalDateTime agora = LocalDateTime.now();

        // Cálculo em anos/meses/dias
        Period periodo = Period.between(dataInicial.toLocalDate(), agora.toLocalDate());

        // Cálculo em horas/minutos/segundos (Duration)
        Duration duracao = Duration.between(dataInicial, agora);
        long totalSegundos = duracao.getSeconds();

        long diasTotais = totalSegundos / (24 * 3600);
        long horas = (totalSegundos % (24 * 3600)) / 3600;
        long minutos = (totalSegundos % 3600) / 60;
        long segundos = totalSegundos % 60;

        // Saída formatada
        System.out.println("\nData inicial: " + dataInicial.format(formatter));
        System.out.println("Data atual:   " + agora.format(formatter));
        System.out.println("-----------------------------------");
        System.out.println("Diferença em anos/meses/dias:");
        System.out.println(periodo.getYears() + " anos, " +
                           periodo.getMonths() + " meses e " +
                           periodo.getDays() + " dias.");
        System.out.println("-----------------------------------");
        System.out.println("Diferença detalhada:");
        System.out.println(diasTotais + " dias, " +
                           horas + " horas, " +
                           minutos + " minutos e " +
                           segundos + " segundos.");
    }
}
