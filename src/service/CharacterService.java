package service;

import enums.KeyCharacter;
import models.Characters;
import models.Product;

import java.util.List;

public interface CharacterService {
    void deleteCharacterByKeyName(KeyCharacter key);
    void deleteAllCharacters();
}
