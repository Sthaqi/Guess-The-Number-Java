public class Main {
    public static void main(String[] args) {
        // Krijojme lojen me numra nga 1 deri ne 100, dhe me 7 tentativa maksimale
        GuessingGame loja = new GuessingGame(1, 100, 7);
        loja.start();
    }
}