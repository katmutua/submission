[![CI with Maven](https://github.com/katmutua/submission/actions/workflows/blank.yml/badge.svg)](https://github.com/katmutua/submission/actions/workflows/blank.yml)

This repository contains a code review of `SimpleCache` and a hierarchy filter.
The filter keeps a node only if it and all its ancestors match the given rule.

## Table of contents

- [Setup and test instructions](setup.md)
- [Code review](code-review)
  - [Original cache code](code-review/code-snippet.md)
  - [Review findings and recommendations](code-review/code-review-notes.md)
- [Hierarchy data structure](hierarchy-data-structure)
  - [Overview and example](hierarchy-data-structure/README.md)
  - [Hierarchy interface and filter](hierarchy-data-structure/src/Hierarchy.kt)
  - [Array implementation](hierarchy-data-structure/src/ArrayBasedHierarchy.kt)
  - [Test strategy](hierarchy-data-structure/test/tests.md) and [test cases](hierarchy-data-structure/test/FilterTest.kt)
