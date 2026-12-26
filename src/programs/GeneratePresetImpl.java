package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.GeneratePreset;

import java.util.*;

public class GeneratePresetImpl implements GeneratePreset {

    @Override
    public Army generate(List<Unit> unitList, int maxPoints) {
        Army army = new Army();
        int remainingPoints = maxPoints;
        List<Unit> sortedUnits = new ArrayList<>(unitList);

        sortedUnits.sort((first, second) -> {
            double firstAttackRatio = (double) first.getBaseAttack() / first.getCost();
            double secondAttackRatio = (double) second.getBaseAttack() / second.getCost();
            int attackCompare = Double.compare(secondAttackRatio, firstAttackRatio);

            if (attackCompare != 0) {
                return attackCompare;
            }

            double firstHealthRatio = (double) first.getHealth() / first.getCost();
            double secondHealthRatio = (double) second.getHealth() / second.getCost();
            return Double.compare(secondHealthRatio, firstHealthRatio);
        });

        Map<String, Integer> unitsByType = new HashMap<>();
        Queue<Unit> unitQueue = new LinkedList<>(sortedUnits);

        List<int[]> freeCells = new ArrayList<>(63);
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 21; y++) {
                freeCells.add(new int[]{x, y});
            }
        }
        Collections.shuffle(freeCells);
        int nextCell = 0;

        while (remainingPoints > 0 && !unitQueue.isEmpty() && nextCell < freeCells.size()) {
            Unit template = unitQueue.peek();
            String type = template.getUnitType();
            int count = unitsByType.getOrDefault(type, 0);

            if (count >= 11 || remainingPoints < template.getCost()) {
                unitQueue.poll();
                continue;
            }

            int number = count + 1;
            int[] coordinates = freeCells.get(nextCell++);
            int x = coordinates[0];
            int y = coordinates[1];

            Unit unit = new Unit(
                    type + " " + number,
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

            army.getUnits().add(unit);
            unitsByType.put(type, number);
            remainingPoints -= template.getCost();
        }

        army.setPoints(maxPoints - remainingPoints);
        return army;
    }
}
