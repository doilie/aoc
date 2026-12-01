package aoc2026.day1;

import java.util.*;

public class CommonIdList
{
    private final Map<String, Integer> idCount = new HashMap<>();
    private final List<String> idsSortedByMaxCount;

    CommonIdList(String[] idList)
    {
        for (String id : idList)
        {
            if (!id.isBlank())
            {
                idCount.putIfAbsent(id, 0);
                idCount.compute(id, (k, count) -> count + 1);
            }
        }
        List<Map.Entry<String, Integer>> sorted = idCount.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .toList();

        idsSortedByMaxCount = sorted.stream().map(Map.Entry::getKey).toList();
    }

    public List<String> getIdsByCountRanking(int numToGet)
    {
        if (numToGet < 0)
        {
            return idsSortedByMaxCount.subList(idsSortedByMaxCount.size() + numToGet, idsSortedByMaxCount.size());
        }
        return idsSortedByMaxCount.subList(0, numToGet);
    }

}
