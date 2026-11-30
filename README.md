# ICS 4U0 — Playground: Searching

## Exercise

A place to practise writing searches from memory. `src/SearchPlayground.java` has two arrays of data and an empty method for each search. Write each method from its Javadoc, then use `main` to try them out however you like.

1. **`linearSearch(a, target)`** checks each element in order and returns the index of the first match, or `-1`.
2. **`binarySearch(a, target)`** checks the middle of a **sorted** array and throws away half each time. It returns an index where `target` is, or `-1`.

- **Write the searches yourself.** No `Arrays.binarySearch` (a test checks).
- **Don't change the method headers.** Anything else in the file is yours to change.
- Try writing each one without looking at your notes first. Check the notes only when you're stuck.

---

## The data

| Array | What it holds | Length |
|-------|---------------|--------|
| `data` | different whole numbers from 1 to 9999, in no particular order | 1,000 |
| `sortedData` | the same numbers, smallest to largest | 1,000 |

Binary search only works on `sortedData`. Some things to try in `main`:

- Search both arrays for the same value. Do you get the same index?
- Search for a value that isn't there.
- Run `binarySearch` on `data` (unsorted). What goes wrong?
- Add a counter and see how many elements each search checks.

---

## Testing

- Test your code yourself first.
- Open the **Testing** panel from the sidebar (flask icon) and click ▶ **Run Tests**.

A green check next to a test means it passed; a red X means it failed and will show you the expected vs. actual output.
