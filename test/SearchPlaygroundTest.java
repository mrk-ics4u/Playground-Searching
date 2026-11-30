/*
 * SearchPlaygroundTest.java -- unit tests for the Searching playground
 * ICS 4U0 - Playground: Searching
 *
 * Two kinds of tests:
 *   - Method tests call linearSearch and binarySearch directly, on the
 *     playground data and on small arrays.
 *   - A structure test reads src/SearchPlayground.java as text to check
 *     that you wrote the searches yourself (no Arrays.binarySearch).
 * You don't need to change this file -- just run the tests (see README.md)
 * and fix SearchPlayground.java until they all pass.
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

import org.junit.jupiter.api.Test;

public class SearchPlaygroundTest {

    /** Long enough for any working search; short enough to catch a loop that never ends. */
    private static final Duration LIMIT = Duration.ofSeconds(2);

    /** Runs a binary search, failing with a readable message if it never stops. */
    private int binary(int[] a, int target) {
        return assertTimeoutPreemptively(LIMIT, () -> SearchPlayground.binarySearch(a, target),
                "binarySearch never stopped looking for " + target
                        + ". Check that low or high moves past mid every time.");
    }

    // ------------------------------------------------------------------
    // Method tests: linearSearch
    // ------------------------------------------------------------------

    @Test
    public void linearSearchFindsValuesInData() {
        int[] data = SearchPlayground.data.clone();
        assertEquals(0, SearchPlayground.linearSearch(data, data[0]), "searching for data[0]");
        assertEquals(500, SearchPlayground.linearSearch(data, data[500]), "searching for data[500]");
        assertEquals(999, SearchPlayground.linearSearch(data, data[999]), "searching for data[999]");
    }

    @Test
    public void linearSearchChecksTheLastElement() {
        // A loop that stops at a.length - 1 never looks at the last element.
        int[] a = {3, 1, 8};
        assertEquals(2, SearchPlayground.linearSearch(a, 8), "linearSearch({3, 1, 8}, 8)");
    }

    @Test
    public void linearSearchReturnsTheFirstMatch() {
        // Saving the index and keeping going returns the LAST match instead.
        int[] a = {4, 7, 2, 7};
        assertEquals(1, SearchPlayground.linearSearch(a, 7), "linearSearch({4, 7, 2, 7}, 7)");
    }

    @Test
    public void linearSearchReturnsMinusOneWhenMissing() {
        // Returning -1 inside the loop (in an else) gives up after one element.
        int[] a = {4, 7, 2, 9};
        assertEquals(-1, SearchPlayground.linearSearch(a, 5), "linearSearch({4, 7, 2, 9}, 5)");
        assertEquals(2, SearchPlayground.linearSearch(a, 2), "linearSearch({4, 7, 2, 9}, 2)");
        assertEquals(-1, SearchPlayground.linearSearch(new int[0], 5), "linearSearch on an empty array");
    }

    // ------------------------------------------------------------------
    // Method tests: binarySearch
    // ------------------------------------------------------------------

    @Test
    public void binarySearchFindsEveryValueInSortedData() {
        int[] a = SearchPlayground.sortedData.clone();
        for (int i = 0; i < a.length; i++) {
            assertEquals(i, binary(a, a[i]), "searching sortedData for " + a[i] + " (at index " + i + ")");
        }
    }

    @Test
    public void binarySearchFindsTheFirstAndLastElement() {
        // A loop that runs while (low < high) stops one step early and
        // misses a value at either end.
        int[] a = {2, 5, 8, 12, 16, 23, 38};
        assertEquals(0, binary(a, 2), "searching for the first element");
        assertEquals(6, binary(a, 38), "searching for the last element");
        assertEquals(0, binary(new int[] {5}, 5), "searching a one-element array");
    }

    @Test
    public void binarySearchStopsWhenValueIsMissing() {
        // low = mid or high = mid (instead of mid + 1 / mid - 1) can loop forever.
        int[] a = {2, 5, 8, 12, 16, 23, 38};
        assertEquals(-1, binary(a, 1), "searching for a value smaller than everything");
        assertEquals(-1, binary(a, 40), "searching for a value larger than everything");
        assertEquals(-1, binary(a, 13), "searching for a value between two elements");
        assertEquals(-1, binary(new int[0], 5), "searching an empty array");
    }

    @Test
    public void binarySearchGoesTheRightWay() {
        // Swapping the two halves (low = mid + 1 when a[mid] > target)
        // searches the half that can't contain the target.
        int[] a = {1, 3, 5, 7, 9, 11, 13, 15, 17};
        assertEquals(1, binary(a, 3), "searching for 3");
        assertEquals(7, binary(a, 15), "searching for 15");
    }

    // ------------------------------------------------------------------
    // Structure test: reads SearchPlayground.java as text
    // ------------------------------------------------------------------

    /** SearchPlayground.java with // and block comments removed. */
    private String exerciseCode() {
        Path path = Path.of("src", "SearchPlayground.java");
        if (!Files.exists(path)) {
            path = Path.of("..", "src", "SearchPlayground.java");
        }
        try {
            String code = Files.readString(path, StandardCharsets.UTF_8);
            code = code.replaceAll("(?s)/\\*.*?\\*/", "");
            code = code.replaceAll("//[^\n]*", "");
            return code;
        } catch (IOException e) {
            fail("Couldn't read src/SearchPlayground.java: " + e.getMessage());
            return null;
        }
    }

    @Test
    public void searchesAreWrittenByHand() {
        String code = exerciseCode();
        assertFalse(code.matches("(?s).*\\bArrays\\s*\\.\\s*binarySearch.*"),
                "Write binarySearch yourself. Don't call Arrays.binarySearch.");
        assertFalse(code.matches("(?s).*\\bArrays\\s*\\.\\s*asList.*"),
                "Write linearSearch yourself. Don't turn the array into a List and use indexOf.");
    }
}
