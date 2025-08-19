# Composite Design Pattern - Study Notes

## Overview
The Composite Design Pattern is a **structural design pattern** that allows you to compose objects into tree-like structures to represent part-whole hierarchies. It lets clients treat individual objects and compositions of objects uniformly.

## Key Concepts

### Purpose
- Compose objects into tree structures to represent part-whole hierarchies
- Let clients treat individual objects and compositions of objects uniformly
- Simplify client code by eliminating the need to distinguish between simple and complex elements

### When to Use
- When you want to represent part-whole hierarchies of objects
- When you want clients to ignore the difference between compositions of objects and individual objects
- When the structure can be represented as a tree
- When you want to add new component types without changing existing code

## Structure

### Core Components

1. **Component (Abstract)**
   - Declares the interface for objects in the composition
   - Implements default behavior for the interface common to all classes
   - Declares an interface for accessing and managing child components

2. **Leaf (Concrete Component)**
   - Represents leaf objects in the composition (has no children)
   - Defines behavior for primitive objects in the composition

3. **Composite (Container)**
   - Defines behavior for components having children
   - Stores child components
   - Implements child-related operations in the Component interface

## UML Diagram
```
    Component
    +operation()
    +add(Component)
    +remove(Component)
    +getChild(int)
         |
    +----+----+
    |         |
   Leaf    Composite
+operation() +operation()
             +add(Component)
             +remove(Component)
             +getChild(int)
             -children: List<Component>
```

## Implementation Example

### File System Example

```java
// Component interface
abstract class FileSystemComponent {
    protected String name;
    
    public FileSystemComponent(String name) {
        this.name = name;
    }
    
    // Operations that make sense for both files and directories
    public abstract void display(String indent);
    public abstract int getSize();
    
    // Operations for composite objects (directories)
    public void add(FileSystemComponent component) {
        throw new UnsupportedOperationException("Cannot add to a file");
    }
    
    public void remove(FileSystemComponent component) {
        throw new UnsupportedOperationException("Cannot remove from a file");
    }
    
    public FileSystemComponent getChild(int index) {
        throw new UnsupportedOperationException("No children in a file");
    }
}

// Leaf - represents files
class File extends FileSystemComponent {
    private int size;
    
    public File(String name, int size) {
        super(name);
        this.size = size;
    }
    
    @Override
    public void display(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + " bytes)");
    }
    
    @Override
    public int getSize() {
        return size;
    }
}

// Composite - represents directories
class Directory extends FileSystemComponent {
    private List<FileSystemComponent> children = new ArrayList<>();
    
    public Directory(String name) {
        super(name);
    }
    
    @Override
    public void add(FileSystemComponent component) {
        children.add(component);
    }
    
    @Override
    public void remove(FileSystemComponent component) {
        children.remove(component);
    }
    
    @Override
    public FileSystemComponent getChild(int index) {
        return children.get(index);
    }
    
    @Override
    public void display(String indent) {
        System.out.println(indent + "Directory: " + name);
        for (FileSystemComponent component : children) {
            component.display(indent + "  ");
        }
    }
    
    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemComponent component : children) {
            totalSize += component.getSize();
        }
        return totalSize;
    }
}
```

### Client Usage
```java
public class CompositePatternExample {
    public static void main(String[] args) {
        // Create files
        File file1 = new File("document.txt", 1024);
        File file2 = new File("image.jpg", 2048);
        File file3 = new File("video.mp4", 5120);
        
        // Create directories
        Directory rootDir = new Directory("root");
        Directory documentsDir = new Directory("documents");
        Directory mediaDir = new Directory("media");
        
        // Build the tree structure
        rootDir.add(documentsDir);
        rootDir.add(mediaDir);
        
        documentsDir.add(file1);
        mediaDir.add(file2);
        mediaDir.add(file3);
        
        // Display the entire structure
        rootDir.display("");
        
        // Get total size
        System.out.println("Total size: " + rootDir.getSize() + " bytes");
    }
}
```

## Advantages

1. **Uniform Treatment**: Clients can treat simple and complex objects uniformly
2. **Easy to Add New Components**: New types of components can be added without changing existing code
3. **Flexible Structure**: Can create complex tree structures dynamically
4. **Recursive Composition**: Operations are naturally recursive
5. **Single Responsibility**: Each class has a single reason to change

## Disadvantages

1. **Over-generalization**: Can make the design overly general, making it harder to restrict components
2. **Type Safety**: Difficult to restrict the types of components in a composite
3. **Performance**: Tree traversal can be expensive for large structures
4. **Complexity**: Can add unnecessary complexity for simple cases

## Real-World Examples

### 1. GUI Components
```java
// Swing/AWT components (JPanel can contain other components)
JPanel panel = new JPanel();
panel.add(new JButton("OK"));
panel.add(new JLabel("Name:"));
panel.add(new JTextField());
```

### 2. Document Structure
- Word processors (documents contain sections, sections contain paragraphs, paragraphs contain words)
- HTML DOM (elements can contain other elements)

### 3. Menu Systems
- Menus can contain menu items or submenus
- Submenus can contain more items or nested submenus

### 4. Organization Hierarchy
- Companies have departments
- Departments have employees or sub-departments
- All can perform common operations (calculate budget, count employees)

## Key Points for Exam

### Remember These Facts:
1. **Pattern Type**: Structural Pattern
2. **Intent**: Compose objects into tree structures to represent part-whole hierarchies
3. **Key Participants**: Component, Leaf, Composite
4. **Structure**: Tree-like hierarchy
5. **Transparency**: Clients treat individual objects and compositions uniformly

### Common Interview Questions:
1. **Q: What's the difference between Composite and Decorator patterns?**
   - A: Composite focuses on part-whole hierarchies and tree structures, while Decorator adds responsibilities to objects

2. **Q: When would you use Composite over simple inheritance?**
   - A: When you need to represent hierarchical structures and want uniform treatment of individual and composite objects

3. **Q: What are the trade-offs of using Composite pattern?**
   - A: Flexibility vs. type safety, simplicity for clients vs. potential over-generalization

## Code Template for Quick Reference

```java
// Component
abstract class Component {
    public abstract void operation();
    public void add(Component c) { throw new UnsupportedOperationException(); }
    public void remove(Component c) { throw new UnsupportedOperationException(); }
    public Component getChild(int i) { throw new UnsupportedOperationException(); }
}

// Leaf
class Leaf extends Component {
    public void operation() {
        // Leaf-specific behavior
    }
}

// Composite
class Composite extends Component {
    private List<Component> children = new ArrayList<>();
    
    public void operation() {
        for (Component child : children) {
            child.operation();
        }
    }
    
    public void add(Component c) { children.add(c); }
    public void remove(Component c) { children.remove(c); }
    public Component getChild(int i) { return children.get(i); }
}
```

## Summary
The Composite pattern is essential for creating flexible tree structures where individual objects and compositions can be treated uniformly. It's particularly useful in UI frameworks, document processing, and organizational hierarchies. Master this pattern by understanding its tree structure and the uniform interface it provides to clients.

---
*Study Tip: Practice implementing the pattern with different examples like mathematical expressions, graphic shapes, or menu systems to solidify your understanding.*
