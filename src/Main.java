import br.com.jhonnynho.models.Music;
import br.com.jhonnynho.models.Rating;
import br.com.jhonnynho.service.Requests;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    static void main() throws IOException {
        Scanner scanner = new Scanner(System.in);
        Requests request = new Requests();
        boolean reviewSaved = false;

        System.out.println(" * --- Bem-Vindo ao songRate --- * ");

        System.out.println("Digite o nome da música que deseja avaliar: ");
        String searchName = scanner.nextLine();

        System.out.println("Digite o nome do artista: ");
        String searchArtist = scanner.nextLine();

        System.out.println("\n  Buscando na base de dados...");
        Music songFound = request.searches(searchName, searchArtist);


        if(songFound != null){
            System.out.println(" \uD83D\uDCBF Música Encontrada");
            System.out.println("Título Oficial: " + songFound.getSongTitle());
            System.out.println("Artista: " + songFound.getArtistName());


            while (!reviewSaved) {
                System.out.println("\n --- Chegou a hora de avaliar! ---");
                System.out.println("Quantas estrelas você acha que essa música merece?");
                double stars = scanner.nextDouble();
                scanner.nextLine();

                System.out.println("Escreva o que você achou dela!");
                String review = scanner.nextLine();

                try {
                    Rating newReview = new Rating(review, stars);
                    songFound.addRating(newReview);

                    System.out.println("Sua avaliação foi salva com sucesso!");
                    System.out.println("Resumo da avaliação: " + newReview.toString());

                    reviewSaved = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("\n Erro ao salvar avaliação: " + e.getMessage());
                    System.out.println("Por favor, refaça a busca e digite uma nota válida.");
                }
            }

            Gson gson  = new GsonBuilder().setPrettyPrinting().create();

            try(FileWriter writer = new FileWriter("review.json")){
                gson.toJson(songFound, writer);
                System.out.println("O arquivo de review foi gerado com sucesso");
            } catch (IOException e){
                System.out.println("Erro ao gerar arquivo JSON: " + e.getMessage());
            }

        } else {
            System.out.println("Acho que nossa coleção de discos precisa ser atualizada \uD83D\uDE3F");
            System.out.println("Verifique se o nome está correto e tente novamente.");
        }

    }
}