/**
 * Demo credentials for TTMD (use these in your Oracle DB seed or for testing).
 * Backend must have these users created with BCrypt-hashed passwords.
 *
 * Suggested seed (Oracle): insert users with these IDs and BCrypt hash of the password.
 * Password "admin123" BCrypt hash example (cost 10): $2a$10$...
 */
export const DEMO_CREDENTIALS = {
  admin: { userId: 'admin', passWord: 'admin123', role: 'ADMIN' },
  pm:    { userId: 'pm1',   passWord: 'pm123',    role: 'PM' },
  employee: { userId: 'emp1', passWord: 'emp123', role: 'EMPLOYEE' }
} as const;

export const DEMO_HINTS = [
  'Admin: admin / admin123',
  'PM: pm1 / pm123',
  'Employee: emp1 / emp123'
];
