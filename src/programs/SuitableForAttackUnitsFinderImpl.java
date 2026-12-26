package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.SuitableForAttackUnitsFinder;

import java.util.ArrayList;
import java.util.List;

public class SuitableForAttackUnitsFinderImpl implements SuitableForAttackUnitsFinder {

    @Override
    public List<Unit> getSuitableUnits(List<List<Unit>> unitsByRow, boolean isLeftArmyTarget) {
        List<Unit> suitableUnits = new ArrayList<>();
        boolean[][] occupiedCells = new boolean[3][21];

        for (List<Unit> unitsAtX : unitsByRow) {
            for (Unit unit : unitsAtX) {
                if (unit.isAlive()) {
                    int x = unit.getxCoordinate();
                    int y = unit.getyCoordinate();
                    if (x >= 0 && x < 3 && y >= 0 && y < 21) {
                        occupiedCells[x][y] = true;
                    }
                }
            }
        }

        for (List<Unit> unitsAtX : unitsByRow) {
            for (Unit unit : unitsAtX) {
                if (!unit.isAlive()) {
                    continue;
                }

                int x = unit.getxCoordinate();
                int y = unit.getyCoordinate();
                int neighbourX = isLeftArmyTarget ? x + 1 : x - 1;

                boolean protectedByAlly = y >= 0 && y < 21
                        && neighbourX >= 0 && neighbourX < 3
                        && occupiedCells[neighbourX][y];

                if (!protectedByAlly) {
                    suitableUnits.add(unit);
                }
            }
        }

        return suitableUnits;
    }
}
