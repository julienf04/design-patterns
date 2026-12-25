### Example description:

We have a system that needs to save elements in a data structures.
Unfortunately, the language we're using doesn't provide the
data structures we need.
We need the following data structures:
- A List
- A File (as a persistence data structure)

We need a way to traverse the collections, no matter what it is,
and we could even want to traverse the same collection in different
places the same time. And also traverse the same collection with
different traversal algorithms.

A good way to do that is by using the iterator design pattern.