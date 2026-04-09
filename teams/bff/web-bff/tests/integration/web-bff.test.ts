import request from 'supertest';
import app from '../../src/index';

describe('Uweb-bff API', () => {
  it('should get all web-bffs', async () => {
    const response = await request(app).get('/api/v1/web-bffs');
    expect(response.status).toBe(200);
    expect(Array.isArray(response.body)).toBe(true);
  });

  it('should create a web-bff', async () => {
    const data = { name: 'Test', description: 'Test description' };
    const response = await request(app)
      .post('/api/v1/web-bffs')
      .send(data);
    expect(response.status).toBe(201);
    expect(response.body.name).toBe(data.name);
  });
});
