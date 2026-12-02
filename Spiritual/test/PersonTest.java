import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class PersonTest {
        Person person;

        @BeforeEach
        public void setUp(){
            person = new Person("Fola");
        }

        @Test
        public void testThatPersonCanAddProblem() {
//            Person person = new Person("Fola");
            Problem problem = new Problem("School fees", ProblemType.FINANCIAL);

            person.addProblem(problem);

            assertEquals(1, person.getUnsolvedProblems().size());
        }

        @Test
        public void testThatPersonCanSolveProblem() {
//            Person person = new Person("Fola");
            Problem problem = new Problem("School fees", ProblemType.FINANCIAL);

            person.addProblem(problem);
            person.solveProblem(problem);

            assertTrue(problem.isSolved());
        }

        @Test
        public void testThatPersonCanGetOnlyUnsolvedProblems() {
//            Person person = new Person("Fola");

            Problem problem1 = new Problem("School fees", ProblemType.FINANCIAL);
            Problem problem2 = new Problem("Learn Java", ProblemType.EDUCATION);

            person.addProblem(problem1);
            person.addProblem(problem2);

            person.solveProblem(problem1);

            assertEquals(1, person.getUnsolvedProblems().size());
            assertEquals("Learn Java", person.getUnsolvedProblems().get(0).getName());
        }
    }

