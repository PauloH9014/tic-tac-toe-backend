package Domain.Model;

import Domain.Enums.Simbolo;

public class PlayerBot extends Player{

    public PlayerBot(String namePlayer, Simbolo simbolo) {
        super(namePlayer, simbolo);
    }

    @Override
    public void jogadaPlayer(String colum, String line) {
    }
}
