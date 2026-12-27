package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> suitableUnits = new ArrayList<>();
        if (unitsByRow == null) {
            return suitableUnits;
        }

        Set<String> occupied = new HashSet<>();
        for (List<Unit> row : unitsByRow) {
            if (row == null) continue;
            for (Unit unit : row) {
                if (unit != null && unit.isAlive()) {
                    occupied.add(unit.getxCoordinate() + ":" + unit.getyCoordinate());
                }
            }
        }

        for (List<Unit> row : unitsByRow) {
            if (row == null) continue;
            for (Unit unit : row) {
                if (unit == null || !unit.isAlive()) {
                    continue;
                }
                int x = unit.getxCoordinate();
                int y = unit.getyCoordinate();
                int frontX = isLeftArmyTarget ? (x + 1) : (x - 1);
                if (!occupied.contains(frontX + ":" + y)) {
                    suitableUnits.add(unit);
                }
            }
        }

        return suitableUnits;
    }
}
