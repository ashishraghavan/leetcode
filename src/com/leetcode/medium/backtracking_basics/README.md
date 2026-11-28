The easiest way to untangle for loop + recursion is to separate their two jobs:

The for loop moves HORIZONTALLY (trying different choices at the current step).

The recursive call backTrack(...) moves VERTICALLY (diving deeper with the choice you just made).

When you call backTrack(...) inside a for loop, the current loop freezes on that exact line until the entire vertical dive underneath it finishes and comes back.