package aoc2026.day1;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class CommonIdListTest
{
    private static final String SMALL_SAMPLE = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76""";

    @Test
    void testTop3()
    {
        CommonIdList commonIdList = new CommonIdList(SMALL_SAMPLE.split("\\n"));
        List<String> top3 = commonIdList.getIdsByCountRanking(3);
        Assertions.assertEquals(3, top3.size());
        Assertions.assertEquals("57", top3.get(0));
        Assertions.assertEquals("43", top3.get(1));
        Assertions.assertEquals("76", top3.get(2));
        Assertions.assertEquals(186276, Integer.parseInt(top3.get(0)) * Integer.parseInt(top3.get(1)) * Integer.parseInt(top3.get(2)));
    }


    @Test
    void testBottom3()
    {
        CommonIdList commonIdList = new CommonIdList(SMALL_SAMPLE.split("\\n"));
        List<String> bottom3 = commonIdList.getIdsByCountRanking(-3);
        Assertions.assertEquals(3, bottom3.size());
        Assertions.assertEquals("78", bottom3.get(0));
        Assertions.assertEquals("45", bottom3.get(1));
        Assertions.assertEquals("55", bottom3.get(2));
        Assertions.assertEquals(193050, Integer.parseInt(bottom3.get(0)) * Integer.parseInt(bottom3.get(1)) * Integer.parseInt(bottom3.get(2)));
    }


}


