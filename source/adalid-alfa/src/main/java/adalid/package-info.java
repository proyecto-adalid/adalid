/**
 * The root package for the Adalid framework, an advanced Model-Driven Architecture (MDA) code generation engine.
 * <p>
 * The {@code adalid} package serves as the primary namespace for the framework's entire infrastructure. Adalid is designed to transform abstract 
 * domain models, business logic expressions, and user interface definitions into functional source code, database scripts, and project structures. 
 * This root package orchestrates the core abstractions and concrete platform generators through a strictly decoupled architecture.
 * </p>
 *
 * <h2>Architectural Sub-packages</h2>
 * <ul>
 *   <li><b>{@link adalid.commons}:</b> The foundational bedrock providing cross-cutting concerns, execution context (TLB), project parsing, 
 *       and infrastructure tools. It operates independently of the domain logic.</li>
 *   <li><b>{@link adalid.core}:</b> The heart of the MDA meta-model. It defines the abstract structures for entities, operations, presentation 
 *       layers, and the expression engine without tying them to any specific technological implementation.</li>
 *   <li><b>{@link adalid.jee2}:</b> The concrete implementation targeting Java Enterprise Edition architectures. It translates the abstract 
 *       meta-model from {@code core} into enterprise-grade web applications, handling security, routing, and project dependencies.</li>
 *   <li><b>{@link adalid.util}:</b> A comprehensive suite of system-level utilities, specialized data structures, external integration helpers, 
 *       and execution mechanisms utilized across the entire framework.</li>
 * </ul>
 * 
 * <p>
 * The framework enforces strict separation of concerns among these four main modules to ensure maintainability and high extensibility for 
 * future target platform generators.
 * </p>
 */
package adalid;
