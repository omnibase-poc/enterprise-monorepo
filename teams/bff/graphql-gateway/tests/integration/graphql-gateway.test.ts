import request from 'supertest';
import app from '../../src/index';

describe('Ugraphql-gateway API', () => {
  it('should get all graphql-gateways', async () => {
    const response = await request(app).get('/api/v1/graphql-gateways');
    expect(response.status).toBe(200);
    expect(Array.isArray(response.body)).toBe(true);
  });

  it('should create a graphql-gateway', async () => {
    const data = { name: 'Test', description: 'Test description' };
    const response = await request(app)
      .post('/api/v1/graphql-gateways')
      .send(data);
    expect(response.status).toBe(201);
    expect(response.body.name).toBe(data.name);
  });
});
