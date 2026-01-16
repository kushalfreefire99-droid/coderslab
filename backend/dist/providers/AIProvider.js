/**
 * Base class for AI providers with common functionality
 */
export class BaseAIProvider {
    constructor() {
        this.rateLimitStatus = {
            remaining: 1000,
            resetTime: Date.now() + 3600000
        };
    }
    getRateLimitStatus() {
        return this.rateLimitStatus;
    }
    /**
     * Extracts code from markdown code blocks if present
     */
    extractCode(response) {
        // Check if response contains markdown code blocks
        const codeBlockRegex = /```[\w]*\n([\s\S]*?)```/g;
        const matches = [...response.matchAll(codeBlockRegex)];
        if (matches.length > 0) {
            // Return the content of the first code block
            return matches[0][1].trim();
        }
        // If no code blocks, return the response as-is
        return response.trim();
    }
}
