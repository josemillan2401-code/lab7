import java.util.ArrayList;


class SismoInvalidoException extends Exception {
    public SismoInvalidoException(String mensaje) {
        super(mensaje);
    }
}

public class Sismos {

    public static void main(String[] args) {

        ArrayList<String> sismos = new ArrayList<>();

        try {

            String region = " ñuble";
            String epicentro = "  chillan";
            float magnitud = 6.5f;


            if (!(region instanceof String) || !(epicentro instanceof String)) {
                throw new SismoInvalidoException(" la region o epicentro son invalidos ");
            }


            String datos =  " region: " + region + " ;  epicentro: " + epicentro + " ; magnitud : " + magnitud;

            sismos.add(datos);

            System.out.println(" se agrego de forma correcta ");

        } catch (SismoInvalidoException e) {

            System.out.println("error: " + e.getMessage());
        }


        try {

            String region2 = "bio bio ";
            String epicentro2 = " concepcion ";


            String magnitud2 = "fuerte ";

            try {

                Float.parseFloat(magnitud2);

            } catch (Exception e) {

                throw new SismoInvalidoException(" magnitud no es float ");
            }

        } catch (SismoInvalidoException e) {

            System.out.println("excepcion  capturada: " + e.getMessage());
        }



        System.out.print(" lista sismos :");
        for (String s : sismos) {

            System.out.println(s);
        }
    }

}