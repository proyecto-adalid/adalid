/**
 * The root package for the Adalid meta-programming model definitions.
 * <p>
 * This package and its sub-packages serve as the foundational container for all modeling artifacts. It manages the Platform Independent Model (PIM) 
 * definitions—abstracting the domain concepts away from specific code—and facilitates their subsequent translation into Platform Specific Models (PSM) 
 * during the code generation phase.
 * </p>
 *
 * <h2>Meta-Modeling Artifacts</h2>
 * <ul>
 *   <li><b>{@link meta.proyecto} &amp; {@link meta.modulo}:</b> High-level architectural boundaries for projects and logical application modules.</li>
 *   <li><b>{@link meta.entidad} &amp; {@link meta.enumeracion}:</b> Domain data structures representing business objects and static constant lists.</li>
 *   <li><b>{@link meta.paquete}:</b> Namespace definitions and source code grouping strategies.</li>
 *   <li><b>{@link meta.predicado}:</b> Logical conditions and boolean business rules used across the application.</li>
 *   <li><b>{@link meta.psm}:</b> Platform Specific Model attributes, handling database dialets, UI themes, and generator-specific keys.</li>
 * </ul>
 */
package meta;
