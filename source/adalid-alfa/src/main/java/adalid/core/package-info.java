/**
 * Defines the core meta-model and fundamental architectural building blocks for the Adalid framework.
 * <p>
 * The {@code adalid.core} package is the heart of Adalid's Model-Driven Architecture (MDA). It provides the essential classes and abstractions required 
 * to define domain models, specify business rules, describe user interfaces, and dictate application behavior without being tied to specific technologies.
 * </p>
 *
 * <h2>Domain &amp; Persistence Meta-Model</h2>
 * <ul>
 *   <li><b>Entities:</b> Comprehensive class hierarchy defining the nature of domain objects, including {@link adalid.core.AbstractEntity}, 
 *       {@link adalid.core.AbstractPersistentEntity}, {@link adalid.core.AbstractVirtualEntity}, and {@link adalid.core.AbstractProceduralEntity}.</li>
 *   <li><b>Structure &amp; Relationships:</b> Elements such as {@link adalid.core.Key}, {@link adalid.core.Instance}, and {@link adalid.core.Project} 
 *       that manage the overall layout, indexing, and relationships of the modeled domain.</li>
 * </ul>
 *
 * <h2>Business Logic &amp; Behavior</h2>
 * <ul>
 *   <li><b>Operations &amp; Workflows:</b> Classes like {@link adalid.core.Operation}, {@link adalid.core.ProcessOperation}, and 
 *       {@link adalid.core.Transition} that define state changes and procedural business logic.</li>
 *   <li><b>Expressions &amp; Predicates:</b> A robust meta-expression engine ({@link adalid.core.AbstractExpression}) located in the 
 *       {@code expressions} and {@code predicates} sub-packages for evaluating dynamic rules.</li>
 * </ul>
 *
 * <h2>User Interface Meta-Model</h2>
 * <ul>
 *   <li><b>Presentation:</b> Definitions for user interactions including {@link adalid.core.View}, {@link adalid.core.Form}, 
 *       {@link adalid.core.Report}, {@link adalid.core.Page}, and {@link adalid.core.Tab}.</li>
 *   <li><b>Components:</b> Base components like {@link adalid.core.UIComponent} and sub-packages like {@code uic} and {@code page} 
 *       that abstract away the specific web/desktop framework implementations.</li>
 * </ul>
 *
 * <h2>Main Sub-packages</h2>
 * <ul>
 *   <li><b>{@code annotations}:</b> Custom metadata markers that drive the code generation and configuration processes.</li>
 *   <li><b>{@code sql} &amp; {@code data}:</b> Abstractions for database schema modeling and data-related artifacts.</li>
 *   <li><b>{@code programmers} &amp; {@code wrappers}:</b> Foundational contracts for code generation and component wrapping.</li>
 *   <li><b>{@code jee}:</b> Neutral abstractions targeting Java Enterprise Edition architectures.</li>
 *   <li><b>Others:</b> {@code primitives}, {@code comparators}, {@code constants}, {@code enums}, {@code exceptions}, and {@code properties}.</li>
 * </ul>
 */
package adalid.core;
