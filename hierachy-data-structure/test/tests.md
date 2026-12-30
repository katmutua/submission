
### Test Strategy  

### Validation Checks 

Example Scenarios: Invalid declarations checks
Handle data structure declaration concerns
1. no depth values provided 
2. no nodes provided 
3. duplicated nodes 
4. negative indices provided 
5. depth index > size of hierarchy 
6. first node's depth is not 0 
7. more nodes than depth provided 
8. more depths than nodes provided 
9. depth increases by more than one level

Example Scenarios: Filter invocations checks
1. empty hierarchy should never invoke the predicate expression
2. no node satisfies predicate 
3. computation errors in the predicate or the predicate returns an exception 
4. child nodes do not match predicate 
5. parent node does not match the predicate but the child does 
6. parent node matches the predicate but the one child does not 
7. reject matching grandchild if parent fails the predicate 
8. all nodes match the predicate
9. single matching root 
10. single node that does not match predicate 
11. for multiple trees with consecutive rejected previous trees
12. predicate is not invoked for descendants of rejected nodes