/**
 * Provides the foundational cross-cutting concerns, utilities, and infrastructure for the Adalid framework.
 * <p>
 * The {@code adalid.commons} package acts as the bedrock of the framework, remaining completely decoupled from the domain-specific logic, JEE 
 * abstractions, or core generators. It provides:
 * </p>
 *
 * <h2>Context Management</h2>
 * <ul>
 *   <li><b>Thread Local Base (TLB):</b> A thread-safe context ({@link adalid.commons.TLB}) that manages the lifecycle and accessibility of 
 *       {@code Programmer} instances and {@code Wrapper} classes during execution.</li>
 * </ul>
 *
 * <h2>Project Structure &amp; Build Abstractions</h2>
 * <ul>
 *   <li><b>Project Object Model:</b> Components like {@link adalid.commons.AbstractProjectObjectModel} that parse and provide access to Maven 
 *       {@code pom.xml} metadata, versioning, and build timestamps.</li>
 *   <li><b>Project Building:</b> The {@link adalid.commons.ProjectBuilder} interface that defines the contract for compiling and packaging 
 *       projects across various platforms.</li>
 * </ul>
 *
 * <h2>Main Sub-packages</h2>
 * <ul>
 *   <li><b>{@code adalid.commons.properties}:</b> Utilities for reading, managing, and injecting configuration properties.</li>
 *   <li><b>{@code adalid.commons.velocity}:</b> Specialized tools and helpers for the Apache Velocity template engine, facilitating the robust 
 *       code generation processes of Adalid.</li>
 *   <li><b>{@code adalid.commons.i18n} &amp; {@code adalid.commons.bundles}:</b> Internationalization and resource bundle management to support 
 *       multiple languages and locale-specific logic.</li>
 *   <li><b>{@code adalid.commons.connections}:</b> Abstractions for database connectivity and resource acquisition.</li>
 *   <li><b>{@code adalid.commons.util}, {@code list}, and {@code enums}:</b> A wide array of helper classes covering string manipulation, 
 *       collections processing, and shared system enumerations.</li>
 * </ul>
 *
 * <p>
 * This package guarantees complete independence by containing strictly generic capabilities and avoiding any cyclical dependencies with 
 * {@code adalid.core}, {@code adalid.jee2}, or {@code adalid.util}.
 * </p>
 */
package adalid.commons;
