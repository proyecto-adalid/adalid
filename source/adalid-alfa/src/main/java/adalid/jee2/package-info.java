/**
 * Provides the JEE (Java Enterprise Edition) specific meta-model and extensions for the Adalid framework's code generation engine.
 * <p>
 * The {@code adalid.jee2} package builds upon the core abstractions to define the architecture, security, and project structure of robust, 
 * enterprise-grade web applications. It serves as the bridge between the generic domain model and the concrete JEE implementation.
 * </p>
 *
 * <h2>Web Infrastructure &amp; Security</h2>
 * <ul>
 *   <li><b>Application Definition:</b> The {@link adalid.jee2.WebApplication} class defines the root configuration of the generated web application.</li>
 *   <li><b>Authentication &amp; Security:</b> Abstractions for various security mechanisms, including {@link adalid.jee2.WebLoginAuthMethod}, 
 *       {@link adalid.jee2.WebTokenAuthMethod}, {@link adalid.jee2.GoogleSignInAccess}, {@link adalid.jee2.WebTransportGuarantee}, and 
 *       {@link adalid.jee2.StrongPasswordValidatorRules}.</li>
 * </ul>
 *
 * <h2>Project Structure &amp; Dependency Management</h2>
 * <ul>
 *   <li><b>Dependencies:</b> A comprehensive model for managing project libraries and dependencies via {@link adalid.jee2.ProjectDependency}, 
 *       along with its attributes like {@link adalid.jee2.ProjectDependencyScope}, {@link adalid.jee2.ProjectDependencyType}, and 
 *       {@link adalid.jee2.ProjectDependencyClassifier}.</li>
 *   <li><b>Modules:</b> Support for multi-module architectures using {@link adalid.jee2.ProjectModuleType}.</li>
 * </ul>
 *
 * <h2>Application Features &amp; Resources</h2>
 * <ul>
 *   <li><b>Specialized Components:</b> Definitions for specific application behaviors such as background tasks via {@link adalid.jee2.JobSchedule}, 
 *       custom routing via {@link adalid.jee2.SpecialPage}, and resource handling via {@link adalid.jee2.ImageFile}.</li>
 * </ul>
 *
 * <h2>Main Sub-packages</h2>
 * <ul>
 *   <li><b>{@code meta}:</b> Contains specialized meta-model components and extensions specific to the JEE architecture.</li>
 *   <li><b>{@code features}:</b> Encapsulates pluggable functionality and higher-level application features.</li>
 *   <li><b>Others:</b> Supporting packages including {@code bundles} for resources, {@code constants}, and {@code help}.</li>
 * </ul>
 */
package adalid.jee2;
