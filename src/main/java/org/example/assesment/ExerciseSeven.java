package org.example.assesment;


import static org.example.TreeStructure.Main.getSections;

import java.util.ArrayList;
import java.util.List;
import org.example.TreeStructure.Section;
import org.testng.annotations.Test;

public class ExerciseSeven {
  //Найти и записать в sectionList все значения Section после 222?

  @Test
  public void verifyTestSeven() {
    var sections = getSections(400);
    List<Section> sectionList = new ArrayList<>();
  }
}




/*Section1
        |
        |-------Section2
                    |
                    |----- Section3
                                |
                                |_____ множество
                                            |
                                            |----Section445*/

