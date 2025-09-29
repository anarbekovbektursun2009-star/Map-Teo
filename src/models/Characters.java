package models;

import enums.KeyCharacter;

import java.util.List;
import java.util.Map;

public class Characters {
    private Long id;
    private Map<KeyCharacter,List<String>> characterListMap;

    public Characters() {
    }

    public Characters(Long id, Map<KeyCharacter, List<String>> listMap) {
        this.id = id;
        this.characterListMap = listMap;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Map<KeyCharacter, List<String>> getCharacterListMap() {
        return characterListMap;
    }

    public void setCharacterListMap(Map<KeyCharacter, List<String>> characterListMap) {
        this.characterListMap = characterListMap;
    }

    @Override
    public String toString() {
        return "Characters:" +
                "id: " + id +
                ", characterListMap: " + characterListMap +
                "\n";
    }
}
