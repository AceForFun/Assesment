package TreeStructure;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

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
