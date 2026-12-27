package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.List;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> suitableUnits = new ArrayList<>();
        if (unitsByRow == null) {
            return suitableUnits;
        }

        for (List<Unit> row : unitsByRow) {
            if (row == null || row.isEmpty()) {
                continue;
            }

            Unit targetUnit = null;
            for (Unit unit : row) {
                if (unit == null || !unit.isAlive()) {
                    continue;
                }

                if (targetUnit == null) {
                    targetUnit = unit;
                } else if (isLeftArmyTarget) {
                    if (unit.getxCoordinate() > targetUnit.getxCoordinate()) {
                        targetUnit = unit;
                    }
                } else {
                    if (unit.getxCoordinate() < targetUnit.getxCoordinate()) {
                        targetUnit = unit;
                    }
                }
            }

            if (targetUnit != null) {
                suitableUnits.add(targetUnit);
            }
        }

        return suitableUnits;
    }
}