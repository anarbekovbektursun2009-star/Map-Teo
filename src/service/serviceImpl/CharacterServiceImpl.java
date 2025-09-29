package service.serviceImpl;

import db.DataBase;
import enums.KeyCharacter;
import models.Characters;
import service.CharacterService;

public class CharacterServiceImpl implements CharacterService {
    @Override
    public void deleteCharacterByKeyName(KeyCharacter key) {
        for (Characters characters : DataBase.characters) {
            if (characters.getCharacterListMap().containsKey(key)) {
                characters.getCharacterListMap().remove(key);
            }
        }
    }

    @Override
    public void deleteAllCharacters() {
        DataBase.characters.clear();
    }

}

