package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class GeneratePresetImpl implements GeneratePreset {
    private static final int MAX_UNITS_PER_TYPE = 11;
    private static final int FIELD_HEIGHT = 21;
    private static final int COMPUTER_START_X = 24;
    private static final int COMPUTER_COLS = 3;

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        Army computerArmy = new Army();
        List<Unit> selectedUnits = new ArrayList<>();
        if (unitList == null || unitList.isEmpty() || maxPoints <= 0) {
            computerArmy.setUnits(selectedUnits);
            computerArmy.setPoints(0);
            return computerArmy;
        }

        List<Unit> sortedTemplates = new ArrayList<>(unitList);
        sortedTemplates.sort(
                Comparator.comparingDouble((Unit u) -> (double) u.getBaseAttack() / u.getCost())
                        .thenComparingDouble(u -> (double) u.getHealth() / u.getCost())
                        .reversed()
        );

        int currentPoints = 0;
        Set<String> occupiedCoords = new HashSet<>();
        Random random = new Random();

        for (Unit template : sortedTemplates) {
            int countForType = 0;
            while (countForType < MAX_UNITS_PER_TYPE && currentPoints + template.getCost() <= maxPoints) {
                int x;
                int y;
                do {
                    x = COMPUTER_START_X + random.nextInt(COMPUTER_COLS);
                    y = random.nextInt(FIELD_HEIGHT);
                } while (occupiedCoords.contains(x + ":" + y));

                occupiedCoords.add(x + ":" + y);
                countForType++;

                String unitName = template.getUnitType() + " " + countForType;
                Unit newUnit = new Unit(
                        unitName,
                        template.getUnitType(),
                        template.getHealth(),
                        template.getBaseAttack(),
                        template.getCost(),
                        template.getAttackType(),
                        template.getAttackBonuses(),
                        template.getDefenceBonuses(),
                        x,
                        y
                );

                selectedUnits.add(newUnit);
                currentPoints += template.getCost();
            }
        }

        computerArmy.setUnits(selectedUnits);
        computerArmy.setPoints(currentPoints);
        return computerArmy;
    }
}