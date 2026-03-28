import java.util.ArrayList;

class Usuario {
    String nome;
    ArrayList<Playlist> playlists = new ArrayList<>();

    void criarPlaylist(String nome) {
        Playlist nova = new Playlist();
        nova.nome = nome;
        this.playlists.add(nova);
    }

    Playlist getPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) return playlists.get(indice);
        return null;
    }

    void listarPlaylists() {
        for (int i = 0; i < playlists.size(); i++) {
            System.out.println((i + 1) + ". " + playlists.get(i).nome);
        }
    }
}