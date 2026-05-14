package org.example.TreeStructure;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Section {
    private int id;
    private int parentId;
    private List<Section> sections;
    private List<TestCase> testCases;
}
