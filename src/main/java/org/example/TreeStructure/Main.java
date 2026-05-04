package TreeStructure;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    private static List<Section> sectionList = new ArrayList<>();

    public static void main(String[] args) {
        int id = 5;
        Section section = new Section();
        getSec(getSections(10));
    }

    private static void getSec(List<Section> sections) {
        sections.forEach(s -> {
            sectionList.add(s);
            if (!s.getSections().isEmpty()) getSec(s.getSections());
        });
    }

    public static List<Section> getSections(int number) {
        var sectionOne = new Section(1, 0, null, null);
        var sectionTwo = new Section(2, 1, null, null);
        var sectionThree = new Section(3, 1, null, null);
        var sectionFour = new Section(4, 2, null, null);
        var sectionFive = new Section(5, 2, null, null);
        var sectionSix = new Section(6, 5, null, null);
        var testCaseOne = new TestCase(1, 3, "TestCase One");
        var testCaseTwo = new TestCase(2, 3, "TestCase Two");
        var testCaseThree = new TestCase(3, 5, "TestCase Three");
        var testCaseFour = new TestCase(4, 6, "TestCase Four");
        List<Section> sectionList1 = new ArrayList<>();
        for (int i = 7; i < number; i++) {
            sectionList1.add(new Section(i, i - 1, null, null));
        }
        var testCases = List.of(testCaseOne, testCaseTwo, testCaseThree, testCaseFour);
        var sections = new java.util.ArrayList<>(List.of(sectionSix, sectionFive, sectionOne, sectionFour, sectionTwo, sectionThree));
        sections.addAll(sectionList1);
        sections.forEach(section -> {
            var listSections = sections.stream().filter(s ->
                            s.getParentId() == section.getId())
                    .collect(Collectors.toList());
            section.setSections(listSections);
            var listTestCases = testCases.stream().filter(s ->
                    s.getSectionId() == section.getId()).collect(Collectors.toList());
            section.setTestCases(listTestCases);
        });
        sections.removeIf(s -> s.getParentId() != 0);
        return sections;
    }
}
