package br.com.jhonnynho.models;

public class Rating {
    private String rating;
    private double stars;

    public Rating(String rating, double stars) {
        this.rating = rating;
        setStars(stars);
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public double getStars() {
        return stars;
    }

    public void setStars(double stars) {

        if (stars < 0){
            throw new IllegalArgumentException("Tudo bem não gostar desta música, mas você não pode avaliar que menos que zero estrelas!"); //songTitle
        } else if ( stars > 5) {
            throw new IllegalArgumentException("Você é realmente um fã desta, mas você só pode avaliar até 5 estrelas!");
        }
        this.stars = stars;
    }


    @Override
    public String toString() {
        return "Nota: " + stars + " ★ | Resenha: \"" + rating + "\"";
    }
}
