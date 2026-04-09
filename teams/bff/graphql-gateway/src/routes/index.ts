import { Router } from 'express';
import graphql-gatewayRoutes from './graphql-gateway.routes';

const router = Router();

router.use('/graphql-gateways', graphql-gatewayRoutes);

export default router;
