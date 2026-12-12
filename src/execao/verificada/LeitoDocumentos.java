package execao.verificada;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeitoDocumentos {
    public static void main() {
        BufferedReader bufferedReader = null;
        try {

            bufferedReader = new BufferedReader(
                    new FileReader("C:\\javanauta\\object-oriented-programming\\src\\execao\\texto.txt"));

            String linha;
            while ((linha = bufferedReader.readLine()) != null) {
                System.out.println(linha);
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo " + e.getMessage());
            throw new RuntimeException(e);
        }


    }
}
