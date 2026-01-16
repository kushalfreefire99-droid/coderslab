/**
 * Database model interfaces
 */
/**
 * Helper to convert database resource to public format
 */
export function toPublicResource(resource) {
    const { is_public, metadata, ...rest } = resource;
    return {
        ...rest,
        isPublic: is_public === 1,
        metadata: metadata ? JSON.parse(metadata) : undefined
    };
}
