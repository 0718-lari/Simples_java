import objects.Moto;

public class Main {

    public static void main(String[] args) {

        Moto moto = new Moto("Triumph", "Tiger 900");

        System.out.println("Marca: " + moto.getMarca());
        System.out.println("Modelo: " + moto.getModelo());

        moto.setModelo("Tiger 1200");

        System.out.println("Novo modelo: " + moto.getModelo());
    }
}