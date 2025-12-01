/*
 * POO: Relógio analógico com composição (Watch contém 3 Pointers)
 * Conversão tempo digital ↔ posição dos ponteiros (0-59 segundos → 1-12 posições)
 * Cada 5 unidades de tempo = 1 posição no mostrador analógico
 */

public class Main{
    public static void main(String[] args) {
        var scanner = new java.util.Scanner(System.in);
        Watch relogio = new Watch();
        int hora, minuto, segundo;
        System.out.println("Separados por um enter, digite a hora, os minutos e os segundos do relógio: ");
        hora = scanner.nextInt();
        minuto = scanner.nextInt();
        segundo = scanner.nextInt();
        relogio.setTime(hora, minuto,segundo);
        System.out.println(relogio.readHour() + ":" + relogio.readMinute() + ":" + relogio.readSecond());
        System.out.println(relogio.hour.number);
        System.out.println(relogio.minute.number);
        System.out.println(relogio.second.number);
    }
}
